package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSubtract32: ImageVector
    get() {
        if (_PeopleSubtract32 != null) {
            return _PeopleSubtract32!!
        }
        _PeopleSubtract32 = ImageVector.Builder(
            name = "PeopleSubtract32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveTo(27f, 11f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-9.9f, 6.2f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, -2.97f, 8.35f)
                curveToRelative(-1f, 0.28f, -2.19f, 0.45f, -3.63f, 0.45f)
                curveTo(2f, 26f, 2f, 20.15f, 2f, 20.15f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, false, true, 1.1f, 0.2f)
                close()
                moveTo(30.5f, 24f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveTo(18f, 23.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _PeopleSubtract32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSubtract32: ImageVector? = null
