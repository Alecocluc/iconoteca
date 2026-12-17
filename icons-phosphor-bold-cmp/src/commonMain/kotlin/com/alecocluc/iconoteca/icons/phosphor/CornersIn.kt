package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CornersIn: ImageVector
    get() {
        if (_CornersIn != null) {
            return _CornersIn!!
        }
        _CornersIn = ImageVector.Builder(
            name = "CornersIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 96f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(84f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(160f)
                arcTo(12f, 12f, 0f, false, true, 148f, 96f)
                close()
                moveTo(96f, 148f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(84f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(160f)
                arcTo(12f, 12f, 0f, false, false, 96f, 148f)
                close()
                moveToRelative(112f, 0f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(172f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(96f, 36f)
                arcTo(12f, 12f, 0f, false, false, 84f, 48f)
                verticalLineTo(84f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 96f, 36f)
                close()
            }
        }.build()
        return _CornersIn!!
    }

@Suppress("ObjectPropertyName")
private var _CornersIn: ImageVector? = null
