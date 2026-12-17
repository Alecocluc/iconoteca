package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fireplace48: ImageVector
    get() {
        if (_Fireplace48 != null) {
            return _Fireplace48!!
        }
        _Fireplace48 = ImageVector.Builder(
            name = "Fireplace48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcTo(18f, 18f, 0f, false, false, 6f, 22f)
                verticalLineToRelative(13.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(33.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(22f)
                arcTo(18f, 18f, 0f, false, false, 24f, 4f)
                close()
                moveTo(8.5f, 22f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, 31f, 0f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-9.13f)
                arcToRelative(8.84f, 8.84f, 0f, false, false, 3.13f, -6.75f)
                curveToRelative(0f, -2.89f, -1.7f, -4.93f, -3.15f, -6.68f)
                lineToRelative(-0.38f, -0.46f)
                curveToRelative(-1.6f, -1.94f, -2.97f, -3.85f, -2.97f, -6.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.54f, -1.22f)
                curveToRelative(-2.16f, 0.53f, -3.43f, 1.68f, -4.12f, 3.11f)
                arcToRelative(9.73f, 9.73f, 0f, false, false, -0.75f, 3.8f)
                verticalLineTo(19f)
                curveToRelative(-0.02f, 0.41f, -0.03f, 0.72f, -0.06f, 0.97f)
                arcToRelative(9.1f, 9.1f, 0f, false, true, -1.35f, -0.77f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.53f, 0.13f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, -0.15f, 0.15f)
                lineToRelative(-0.37f, 0.41f)
                arcToRelative(11.55f, 11.55f, 0f, false, false, -2.61f, 7.34f)
                arcTo(8.84f, 8.84f, 0f, false, false, 17.64f, 34f)
                horizontalLineTo(8.5f)
                verticalLineTo(22f)
                close()
                moveTo(5.25f, 39.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Fireplace48!!
    }

@Suppress("ObjectPropertyName")
private var _Fireplace48: ImageVector? = null
