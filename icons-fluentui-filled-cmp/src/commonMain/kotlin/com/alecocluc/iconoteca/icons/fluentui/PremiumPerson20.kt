package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PremiumPerson20: ImageVector
    get() {
        if (_PremiumPerson20 != null) {
            return _PremiumPerson20!!
        }
        _PremiumPerson20 = ImageVector.Builder(
            name = "PremiumPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, 0.39f)
                lineToRelative(-2.75f, 5f)
                curveToRelative(-0.15f, 0.27f, -0.11f, 0.6f, 0.08f, 0.84f)
                lineToRelative(7.25f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.16f, 0f)
                lineToRelative(0.48f, -0.59f)
                arcToRelative(3.27f, 3.27f, 0f, false, true, -0.06f, -0.64f)
                curveToRelative(0f, -1.3f, 1f, -2.38f, 2.27f, -2.49f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 0.17f, -4.19f)
                lineToRelative(0.32f, -0.82f)
                horizontalLineToRelative(4.05f)
                lineToRelative(0.02f, -0.02f)
                curveToRelative(0.2f, -0.24f, 0.23f, -0.57f, 0.08f, -0.84f)
                lineToRelative(-2.75f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, -0.39f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(4.16f, 7.5f)
                lineToRelative(1.78f, -3.25f)
                horizontalLineToRelative(1.5f)
                lineTo(6.31f, 7.5f)
                horizontalLineTo(4.16f)
                close()
                moveTo(6.14f, 9f)
                lineToRelative(1.93f, 4.75f)
                lineTo(4.14f, 9f)
                horizontalLineToRelative(2f)
                close()
                moveTo(10f, 14.48f)
                lineTo(7.76f, 9f)
                horizontalLineToRelative(4.39f)
                lineToRelative(-2.16f, 5.48f)
                close()
                moveTo(7.89f, 7.5f)
                lineToRelative(1.14f, -3.25f)
                horizontalLineToRelative(1.95f)
                lineToRelative(1.2f, 3.25f)
                horizontalLineTo(7.88f)
                close()
                moveToRelative(5.88f, 0f)
                lineToRelative(-1.2f, -3.25f)
                horizontalLineToRelative(1.49f)
                lineToRelative(1.78f, 3.25f)
                horizontalLineToRelative(-2.07f)
                close()
                moveTo(17.5f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 17.75f, 12f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _PremiumPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _PremiumPerson20: ImageVector? = null
