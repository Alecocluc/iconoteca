package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldPerson20: ImageVector
    get() {
        if (_ShieldPerson20 != null) {
            return _ShieldPerson20!!
        }
        _ShieldPerson20 = ImageVector.Builder(
            name = "ShieldPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.28f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 3.9f, 2.3f, 6.73f, 6.82f, 8.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0f)
                curveTo(14.69f, 16.23f, 17f, 13.39f, 17f, 9.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, -2.42f)
                close()
                moveTo(10f, 9.5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(-2.5f, 0f, -3.5f, -1.25f, -3.5f, -2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 1.24f, -1f, 2.5f, -3.5f, 2.5f)
                close()
            }
        }.build()
        return _ShieldPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldPerson20: ImageVector? = null
