package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TapDouble48: ImageVector
    get() {
        if (_TapDouble48 != null) {
            return _TapDouble48!!
        }
        _TapDouble48 = ImageVector.Builder(
            name = "TapDouble48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 17.5f)
                arcToRelative(11f, 11f, 0f, true, true, 21.18f, 4.16f)
                lineToRelative(0.2f, 0.05f)
                curveToRelative(0.77f, 0.16f, 1.5f, 0.44f, 2.16f, 0.8f)
                arcToRelative(13.5f, 13.5f, 0f, true, false, -23.96f, 2.17f)
                arcToRelative(7.34f, 7.34f, 0f, false, true, 2.53f, -0.7f)
                arcToRelative(10.95f, 10.95f, 0f, false, true, -2.11f, -6.48f)
                close()
                moveToRelative(20f, 0f)
                curveToRelative(0f, 1.33f, -0.29f, 2.6f, -0.81f, 3.74f)
                lineTo(30f, 20.87f)
                verticalLineTo(17.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -13f, 0.09f)
                verticalLineToRelative(6.14f)
                arcToRelative(9f, 9f, 0f, true, true, 15.5f, -6.23f)
                close()
                moveToRelative(-9f, -4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(9.47f)
                lineToRelative(-1.87f, -0.69f)
                arcToRelative(5.34f, 5.34f, 0f, false, false, -7.1f, 4.13f)
                curveToRelative(-0.15f, 0.88f, 0.32f, 1.73f, 1.11f, 2.08f)
                curveToRelative(7.3f, 3.29f, 10.4f, 6.38f, 11.48f, 8.7f)
                arcToRelative(3.02f, 3.02f, 0f, false, false, 3.03f, 1.79f)
                lineToRelative(6.24f, -0.73f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.6f, -3.1f)
                lineToRelative(2.3f, -8.34f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -4.33f, -7.15f)
                lineTo(28f, 22.5f)
                verticalLineTo(17.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                close()
            }
        }.build()
        return _TapDouble48!!
    }

@Suppress("ObjectPropertyName")
private var _TapDouble48: ImageVector? = null
