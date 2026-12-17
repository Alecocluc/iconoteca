package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier15x32: ImageVector
    get() {
        if (_Multiplier15x32 != null) {
            return _Multiplier15x32!!
        }
        _Multiplier15x32 = ImageVector.Builder(
            name = "Multiplier15x32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.9f)
                lineToRelative(-0.5f, 5.26f)
                arcToRelative(1f, 1f, 0f, false, false, 1.13f, 1.08f)
                lineToRelative(3.28f, -0.43f)
                arcToRelative(2.73f, 2.73f, 0f, true, true, 0.36f, 5.44f)
                horizontalLineToRelative(-0.53f)
                curveToRelative(-0.9f, 0f, -1.77f, -0.38f, -2.39f, -1.04f)
                lineToRelative(-0.37f, -0.4f)
                arcToRelative(1f, 1f, 0f, false, false, -1.46f, 1.37f)
                lineToRelative(0.37f, 0.4f)
                arcToRelative(5.26f, 5.26f, 0f, false, false, 3.85f, 1.67f)
                horizontalLineToRelative(0.53f)
                arcToRelative(4.73f, 4.73f, 0f, true, false, -0.62f, -9.42f)
                lineToRelative(-2.04f, 0.27f)
                lineToRelative(0.3f, -3.1f)
                horizontalLineToRelative(5.34f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6.25f)
                close()
                moveToRelative(10.46f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(1.8f, 1.8f)
                lineToRelative(-1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(1.79f, -1.79f)
                lineToRelative(1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.42f)
                lineToRelative(-1.79f, -1.79f)
                lineToRelative(1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-1.79f, 1.79f)
                lineToRelative(-1.8f, -1.8f)
                close()
                moveTo(11f, 22f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(7.33f, 9.05f)
                arcTo(1f, 1f, 0f, false, true, 8f, 10f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-9.58f)
                curveToRelative(-0.55f, 0.47f, -1.22f, 0.98f, -1.99f, 1.44f)
                arcTo(1f, 1f, 0f, true, true, 3f, 12.14f)
                arcTo(13.27f, 13.27f, 0f, false, false, 6.2f, 9.4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.12f, -0.34f)
                close()
            }
        }.build()
        return _Multiplier15x32!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier15x32: ImageVector? = null
