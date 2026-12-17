package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PremiumPerson20: ImageVector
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
                moveTo(5.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.24f)
                lineToRelative(-3f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, 0.58f)
                lineToRelative(7.49f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.86f, -0.13f)
                lineTo(13.84f, 9f)
                horizontalLineToRelative(3.9f)
                lineToRelative(0.14f, -0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, -0.58f)
                lineToRelative(-3f, -5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(7.27f, 6f)
                lineTo(10f, 16.12f)
                lineTo(7.23f, 9f)
                horizontalLineToRelative(5.54f)
                close()
                moveTo(3.38f, 8f)
                lineToRelative(2.4f, -4f)
                horizontalLineToRelative(1.98f)
                lineToRelative(-1.6f, 4f)
                horizontalLineTo(3.38f)
                close()
                moveToRelative(2.78f, 1f)
                lineToRelative(2.26f, 5.83f)
                lineTo(3.57f, 9f)
                horizontalLineToRelative(2.59f)
                close()
                moveToRelative(1.08f, -1f)
                lineToRelative(1.6f, -4f)
                horizontalLineToRelative(2.32f)
                lineToRelative(1.6f, 4f)
                horizontalLineTo(7.24f)
                close()
                moveToRelative(6.6f, 0f)
                lineToRelative(-1.6f, -4f)
                horizontalLineToRelative(1.98f)
                lineToRelative(2.4f, 4f)
                horizontalLineToRelative(-2.78f)
                close()
                moveToRelative(1.66f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(2.5f, 0f, 3.5f, -1.25f, 3.5f, -2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                curveToRelative(0f, 1.25f, 1f, 2.5f, 3.5f, 2.5f)
                close()
            }
        }.build()
        return _PremiumPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _PremiumPerson20: ImageVector? = null
