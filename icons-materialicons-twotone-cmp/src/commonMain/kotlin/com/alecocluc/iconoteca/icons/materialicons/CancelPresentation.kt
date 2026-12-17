package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CancelPresentation: ImageVector
    get() {
        if (_CancelPresentation != null) {
            return _CancelPresentation!!
        }
        _CancelPresentation = ImageVector.Builder(
            name = "CancelPresentation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 19.1f)
                horizontalLineToRelative(18f)
                verticalLineTo(4.95f)
                horizontalLineTo(3f)
                verticalLineTo(19.1f)
                close()
                moveToRelative(5f, -9.74f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12f, 10.54f)
                lineToRelative(2.59f, -2.59f)
                lineTo(16f, 9.36f)
                lineToRelative(-2.59f, 2.59f)
                lineTo(16f, 14.54f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(12f, 13.36f)
                lineToRelative(-2.59f, 2.59f)
                lineTo(8f, 14.54f)
                lineToRelative(2.59f, -2.59f)
                lineTo(8f, 9.36f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineTo(3f)
                verticalLineTo(5f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(14f)
                close()
                moveTo(9.41f, 15.95f)
                lineTo(12f, 13.36f)
                lineToRelative(2.59f, 2.59f)
                lineTo(16f, 14.54f)
                lineToRelative(-2.59f, -2.59f)
                lineTo(16f, 9.36f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(12f, 10.54f)
                lineTo(9.41f, 7.95f)
                lineTo(8f, 9.36f)
                lineToRelative(2.59f, 2.59f)
                lineTo(8f, 14.54f)
                close()
            }
        }.build()
        return _CancelPresentation!!
    }

@Suppress("ObjectPropertyName")
private var _CancelPresentation: ImageVector? = null
