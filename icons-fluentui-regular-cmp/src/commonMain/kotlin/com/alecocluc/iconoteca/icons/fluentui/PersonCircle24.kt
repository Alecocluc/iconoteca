package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircle24: ImageVector
    get() {
        if (_PersonCircle24 != null) {
            return _PersonCircle24!!
        }
        _PersonCircle24 = ImageVector.Builder(
            name = "PersonCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 13.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(3.14f, 0f, 5f, -2.03f, 5f, -4f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(-2.25f, -5.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 5.5f, 0f)
                close()
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 17f, 0f)
                close()
            }
        }.build()
        return _PersonCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircle24: ImageVector? = null
