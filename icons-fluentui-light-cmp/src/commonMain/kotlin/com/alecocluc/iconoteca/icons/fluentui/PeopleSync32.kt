package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PeopleSync32: ImageVector
    get() {
        if (_PeopleSync32 != null) {
            return _PeopleSync32!!
        }
        _PeopleSync32 = ImageVector.Builder(
            name = "PeopleSync32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveTo(6f, 9.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(23f, 7f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-3f, 4f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-4f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 1.1f, 0.2f)
                curveToRelative(-0.3f, 0.26f, -0.57f, 0.53f, -0.83f, 0.82f)
                arcTo(2.03f, 2.03f, 0f, false, false, 16f, 18f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 0.88f, 0.33f, 2.12f, 1.4f, 3.14f)
                curveTo(5.49f, 24.15f, 7.35f, 25f, 10.5f, 25f)
                curveToRelative(1.42f, 0f, 2.58f, -0.17f, 3.52f, -0.45f)
                curveToRelative(0.02f, 0.34f, 0.06f, 0.68f, 0.11f, 1f)
                curveToRelative(-1f, 0.29f, -2.21f, 0.45f, -3.63f, 0.45f)
                curveToRelative(-3.34f, 0f, -5.48f, -0.9f, -6.78f, -2.14f)
                arcTo(5.37f, 5.37f, 0f, false, true, 2f, 20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(14.5f, 7f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 15f, 0f)
                close()
                moveToRelative(-2.75f, 0f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.85f)
                arcToRelative(3f, 3f, 0f, false, false, -4.4f, -0.9f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.8f, 0.1f)
                curveToRelative(-0.48f, -0.24f, -0.63f, -0.88f, -0.2f, -1.23f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 6.8f, 1.47f)
                verticalLineToRelative(-1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(-2.17f, 2.58f)
                curveToRelative(0.33f, 0.33f, 0.33f, 0.88f, -0.06f, 1.15f)
                arcTo(4.48f, 4.48f, 0f, false, true, 19f, 26.06f)
                verticalLineToRelative(1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.85f)
                arcToRelative(3f, 3f, 0f, false, false, 4.22f, 1.02f)
                curveToRelative(0.3f, -0.19f, 0.7f, -0.2f, 0.96f, 0.06f)
                close()
            }
        }.build()
        return _PeopleSync32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSync32: ImageVector? = null
