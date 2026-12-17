package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CancelPresentation: ImageVector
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
                moveToRelative(0f, 15f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(16f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-5.71f, -9.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(12f, 10.59f)
                lineTo(10.11f, 8.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineTo(10.59f, 12f)
                lineTo(8.7f, 13.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineTo(12f, 13.41f)
                lineToRelative(1.89f, 1.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(13.41f, 12f)
                lineToRelative(1.89f, -1.89f)
                curveToRelative(0.38f, -0.38f, 0.38f, -1.02f, -0.01f, -1.41f)
                close()
            }
        }.build()
        return _CancelPresentation!!
    }

@Suppress("ObjectPropertyName")
private var _CancelPresentation: ImageVector? = null
