package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PeopleCheckmark32: ImageVector
    get() {
        if (_PeopleCheckmark32 != null) {
            return _PeopleCheckmark32!!
        }
        _PeopleCheckmark32 = ImageVector.Builder(
            name = "PeopleCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 16.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(4.53f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
                moveTo(16f, 17f)
                arcToRelative(3f, 3f, 0f, false, true, 1.1f, 0.2f)
                curveToRelative(-0.3f, 0.26f, -0.57f, 0.53f, -0.82f, 0.82f)
                arcTo(2.02f, 2.02f, 0f, false, false, 16f, 18f)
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
                moveTo(10.5f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(23f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveTo(10.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveTo(23f, 8f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _PeopleCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCheckmark32: ImageVector? = null
