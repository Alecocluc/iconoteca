package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonPasskey24: ImageVector
    get() {
        if (_PersonPasskey24 != null) {
            return _PersonPasskey24!!
        }
        _PersonPasskey24 = ImageVector.Builder(
            name = "PersonPasskey24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 16.66f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 2.5f, 0.2f)
                verticalLineTo(17f)
                lineToRelative(1.15f, 1.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(20.5f, 20f)
                lineToRelative(1.16f, 1.16f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0.02f, 0.7f)
                lineToRelative(-1.83f, 1.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, 0.01f)
                lineToRelative(-0.98f, -0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, -0.36f)
                verticalLineToRelative(-5.85f)
                close()
                moveTo(20.5f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveTo(17f, 17.24f)
                verticalLineToRelative(3.7f)
                arcTo(10.67f, 10.67f, 0f, false, true, 12f, 22f)
                curveToRelative(-3.42f, 0f, -5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(8.78f)
                arcTo(4.5f, 4.5f, 0f, false, false, 17f, 17.24f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _PersonPasskey24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPasskey24: ImageVector? = null
