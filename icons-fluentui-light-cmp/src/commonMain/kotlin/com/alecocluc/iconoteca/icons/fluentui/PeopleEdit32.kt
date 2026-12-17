package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PeopleEdit32: ImageVector
    get() {
        if (_PeopleEdit32 != null) {
            return _PeopleEdit32!!
        }
        _PeopleEdit32 = ImageVector.Builder(
            name = "PeopleEdit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveTo(5f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveTo(23f, 8f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-4f, 3f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveTo(2f, 20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                curveToRelative(0f, 0.74f, -0.18f, 1.65f, -0.68f, 2.54f)
                lineToRelative(-2.14f, 2.15f)
                curveToRelative(-1.3f, 0.8f, -3.15f, 1.31f, -5.68f, 1.31f)
                curveToRelative(-3.34f, 0f, -5.48f, -0.9f, -6.78f, -2.14f)
                arcTo(5.37f, 5.37f, 0f, false, true, 2f, 20f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 0.88f, 0.33f, 2.12f, 1.4f, 3.14f)
                curveTo(5.49f, 24.15f, 7.35f, 25f, 10.5f, 25f)
                curveToRelative(3.16f, 0f, 5.02f, -0.85f, 6.1f, -1.86f)
                arcTo(4.37f, 4.37f, 0f, false, false, 18f, 20f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(24.64f, 3.42f)
                lineToRelative(-8.6f, 8.55f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, -1.22f)
                lineToRelative(0.79f, -3.05f)
                curveToRelative(0.12f, -0.46f, 0.35f, -0.88f, 0.69f, -1.21f)
                lineToRelative(8.56f, -8.64f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                close()
            }
        }.build()
        return _PeopleEdit32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleEdit32: ImageVector? = null
