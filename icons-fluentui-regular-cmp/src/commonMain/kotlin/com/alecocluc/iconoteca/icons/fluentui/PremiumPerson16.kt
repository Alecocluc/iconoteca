package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PremiumPerson16: ImageVector
    get() {
        if (_PremiumPerson16 != null) {
            return _PremiumPerson16!!
        }
        _PremiumPerson16 = ImageVector.Builder(
            name = "PremiumPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-2f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.54f)
                lineToRelative(4.9f, 6.03f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.19f, -1.35f)
                lineTo(2.56f, 7f)
                horizontalLineToRelative(2.58f)
                lineToRelative(1.29f, 4.11f)
                curveToRelative(0.2f, -0.3f, 0.48f, -0.57f, 0.8f, -0.76f)
                lineTo(6.19f, 7f)
                horizontalLineToRelative(1.5f)
                arcToRelative(3f, 3f, 0f, false, true, 0.58f, -1f)
                horizontalLineTo(6.14f)
                lineToRelative(0.75f, -3f)
                horizontalLineToRelative(2.22f)
                lineToRelative(0.53f, 2.12f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, -0.12f)
                lineToRelative(-0.5f, -2f)
                horizontalLineToRelative(2.05f)
                lineToRelative(1.5f, 3f)
                horizontalLineToRelative(-0.95f)
                arcToRelative(3f, 3f, 0f, false, true, 0.59f, 1f)
                horizontalLineToRelative(0.12f)
                lineToRelative(-0.09f, 0.1f)
                arcToRelative(3f, 3f, 0f, false, true, 0.08f, 1.5f)
                lineToRelative(1.45f, -1.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, -0.54f)
                lineToRelative(-2f, -4f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(2.3f, 6f)
                lineToRelative(1.5f, -3f)
                horizontalLineToRelative(2.06f)
                lineToRelative(-0.75f, 3f)
                horizontalLineToRelative(-2.8f)
                close()
                moveToRelative(10.2f, 2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(7f, 13.75f, 7f, 12.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _PremiumPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _PremiumPerson16: ImageVector? = null
