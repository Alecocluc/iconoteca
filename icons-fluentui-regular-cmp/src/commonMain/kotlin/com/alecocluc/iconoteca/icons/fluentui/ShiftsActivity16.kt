package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShiftsActivity16: ImageVector
    get() {
        if (_ShiftsActivity16 != null) {
            return _ShiftsActivity16!!
        }
        _ShiftsActivity16 = ImageVector.Builder(
            name = "ShiftsActivity16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.54f)
                arcToRelative(5f, 5f, 0f, true, false, 5.44f, 5.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0.08f)
                arcToRelative(6f, 6f, 0f, true, true, -6.52f, -6.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, 0.46f)
                close()
                moveTo(7.5f, 5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(2.14f, -2.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.28f, 0.96f)
                curveToRelative(0.55f, 0.15f, 1.06f, 0.4f, 1.52f, 0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.57f, -0.82f)
                arcToRelative(5.98f, 5.98f, 0f, false, false, -1.81f, -0.86f)
                close()
                moveToRelative(3.27f, 2.32f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.82f, 0.57f)
                curveToRelative(0.32f, 0.46f, 0.57f, 0.97f, 0.72f, 1.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.96f, -0.28f)
                arcToRelative(5.98f, 5.98f, 0f, false, false, -0.86f, -1.81f)
                close()
            }
        }.build()
        return _ShiftsActivity16!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsActivity16: ImageVector? = null
