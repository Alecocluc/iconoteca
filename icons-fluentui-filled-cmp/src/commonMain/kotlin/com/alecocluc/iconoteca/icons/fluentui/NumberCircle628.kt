package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle628: ImageVector
    get() {
        if (_NumberCircle628 != null) {
            return _NumberCircle628!!
        }
        _NumberCircle628 = ImageVector.Builder(
            name = "NumberCircle628",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 11.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                curveToRelative(0f, -0.87f, -0.3f, -1.61f, -0.79f, -2.14f)
                arcTo(2.95f, 2.95f, 0f, false, false, 14f, 13.5f)
                close()
                moveToRelative(-3.75f, 0.51f)
                arcTo(4.5f, 4.5f, 0f, false, true, 14f, 12f)
                curveToRelative(1.36f, 0f, 2.5f, 0.5f, 3.3f, 1.33f)
                curveToRelative(0.79f, 0.84f, 1.2f, 1.96f, 1.2f, 3.17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 14f, 21f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, -4.1f, -2.18f)
                arcTo(9.07f, 9.07f, 0f, false, true, 8.75f, 14f)
                curveToRelative(0f, -1.82f, 0.4f, -3.54f, 1.25f, -4.83f)
                arcTo(4.64f, 4.64f, 0f, false, true, 14f, 7f)
                curveToRelative(1.88f, 0f, 3.28f, 0.95f, 4.14f, 2.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.28f, 0.77f)
                arcTo(3.17f, 3.17f, 0f, false, false, 14f, 8.5f)
                curveToRelative(-1.23f, 0f, -2.13f, 0.55f, -2.75f, 1.5f)
                curveToRelative(-0.64f, 0.97f, -1f, 2.37f, -1f, 4f)
                verticalLineToRelative(0.01f)
                close()
            }
        }.build()
        return _NumberCircle628!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle628: ImageVector? = null
