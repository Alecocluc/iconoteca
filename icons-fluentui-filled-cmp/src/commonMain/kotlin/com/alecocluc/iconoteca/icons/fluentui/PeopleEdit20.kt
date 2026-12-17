package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleEdit20: ImageVector
    get() {
        if (_PeopleEdit20 != null) {
            return _PeopleEdit20!!
        }
        _PeopleEdit20 = ImageVector.Builder(
            name = "PeopleEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 9f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 6.5f)
                close()
                moveTo(10f, 10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 1.94f)
                lineToRelative(-1.73f, 1.73f)
                curveToRelative(-0.4f, 0.41f, -0.7f, 0.92f, -0.84f, 1.49f)
                lineToRelative(-0.1f, 0.42f)
                curveToRelative(-0.68f, 0.26f, -1.52f, 0.42f, -2.58f, 0.42f)
                curveToRelative(-5.25f, 0f, -5.25f, -4f, -5.25f, -4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(7f, -3.5f)
                arcTo(2.49f, 2.49f, 0f, false, true, 14.5f, 9f)
                arcTo(2.5f, 2.5f, 0f, true, true, 17f, 6.5f)
                close()
                moveToRelative(-1.2f, 3.05f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _PeopleEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleEdit20: ImageVector? = null
