package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleEdit32: ImageVector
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
                moveTo(16f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveTo(27f, 11f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(2f, 20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveToRelative(0f, 1.18f, -0.77f, 2.48f)
                lineToRelative(-2f, 2.02f)
                curveToRelative(-1.26f, 0.78f, -3.08f, 1.35f, -5.73f, 1.35f)
                curveTo(2f, 26f, 2f, 20.15f, 2f, 20.15f)
                verticalLineTo(20f)
                close()
                moveToRelative(27.64f, 1.42f)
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
