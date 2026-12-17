package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PremiumPerson16: ImageVector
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
                moveTo(3.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, 0.4f)
                lineToRelative(-2f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, 0.81f)
                lineToRelative(4.93f, 6.32f)
                curveToRelative(-0.06f, -0.26f, -0.09f, -0.52f, -0.09f, -0.78f)
                curveToRelative(0f, -1f, 0.6f, -1.87f, 1.45f, -2.27f)
                lineTo(6.6f, 7.5f)
                horizontalLineToRelative(0.94f)
                curveToRelative(0.1f, -0.57f, 0.35f, -1.09f, 0.72f, -1.5f)
                horizontalLineTo(6.4f)
                lineToRelative(0.62f, -2.5f)
                horizontalLineToRelative(1.96f)
                lineToRelative(0.42f, 1.7f)
                arcToRelative(3f, 3f, 0f, false, true, 1.5f, -0.17f)
                lineToRelative(-0.38f, -1.53f)
                horizontalLineToRelative(1.28f)
                lineTo(13.13f, 6f)
                horizontalLineToRelative(-0.4f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 0.65f, 2.83f)
                lineToRelative(1.46f, -1.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, -0.81f)
                lineToRelative(-2f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, -0.4f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(-0.88f, 4f)
                lineTo(4.2f, 3.5f)
                horizontalLineToRelative(1.28f)
                lineTo(4.85f, 6f)
                horizontalLineTo(2.87f)
                close()
                moveToRelative(0.61f, 1.5f)
                horizontalLineToRelative(1.55f)
                lineToRelative(1.03f, 3.3f)
                lineToRelative(-2.58f, -3.3f)
                close()
                moveToRelative(9.02f, 0.5f)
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
