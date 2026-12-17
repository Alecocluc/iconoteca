package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShiftsActivity16: ImageVector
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
                moveTo(7.36f, 3.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.21f, -1.49f)
                arcToRelative(6f, 6f, 0f, true, false, 6.79f, 6.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.49f, -0.21f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -5.1f, -5.1f)
                close()
                moveTo(10f, 2.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.5f, 1.4f)
                curveToRelative(0.3f, 0.11f, 0.59f, 0.25f, 0.85f, 0.41f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.8f, -1.27f)
                curveToRelative(-0.37f, -0.22f, -0.75f, -0.4f, -1.15f, -0.55f)
                close()
                moveToRelative(3.11f, 2.51f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.27f, 0.79f)
                curveToRelative(0.16f, 0.26f, 0.3f, 0.55f, 0.4f, 0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.42f, -0.5f)
                curveToRelative(-0.14f, -0.4f, -0.33f, -0.78f, -0.55f, -1.14f)
                close()
                moveTo(8f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(8f)
                verticalLineTo(5.75f)
                close()
            }
        }.build()
        return _ShiftsActivity16!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsActivity16: ImageVector? = null
