package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Washer48: ImageVector
    get() {
        if (_Washer48 != null) {
            return _Washer48!!
        }
        _Washer48 = ImageVector.Builder(
            name = "Washer48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 27.25f)
                arcToRelative(8.25f, 8.25f, 0f, false, true, 16.22f, -2.15f)
                lineToRelative(-0.1f, 0.1f)
                curveToRelative(-0.46f, 0.5f, -0.94f, 1.02f, -1.82f, 1.4f)
                curveToRelative(-1.07f, 0.46f, -2.82f, 0.73f, -5.85f, -0.03f)
                curveToRelative(-3.38f, -0.84f, -5.66f, -0.34f, -7.25f, 0.65f)
                arcToRelative(7.2f, 7.2f, 0f, false, false, -1.16f, 0.9f)
                arcToRelative(8.34f, 8.34f, 0f, false, true, -0.04f, -0.87f)
                close()
                moveTo(6f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(12f)
                close()
                moveToRelative(10f, 2.25f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(8f, -2f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                close()
                moveToRelative(0f, 4.25f)
                arcTo(10.75f, 10.75f, 0f, true, false, 24f, 38f)
                arcToRelative(10.75f, 10.75f, 0f, false, false, 0f, -21.5f)
                close()
            }
        }.build()
        return _Washer48!!
    }

@Suppress("ObjectPropertyName")
private var _Washer48: ImageVector? = null
