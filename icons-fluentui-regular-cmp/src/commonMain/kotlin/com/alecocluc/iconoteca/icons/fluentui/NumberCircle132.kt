package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle132: ImageVector
    get() {
        if (_NumberCircle132 != null) {
            return _NumberCircle132!!
        }
        _NumberCircle132 = ImageVector.Builder(
            name = "NumberCircle132",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveToRelative(2f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.96f, -0.28f)
                verticalLineToRelative(0.02f)
                arcToRelative(4.15f, 4.15f, 0f, false, true, -0.17f, 0.46f)
                curveToRelative(-0.13f, 0.31f, -0.32f, 0.75f, -0.6f, 1.23f)
                arcToRelative(6.68f, 6.68f, 0f, false, true, -2.71f, 2.65f)
                arcToRelative(1f, 1f, 0f, true, false, 0.88f, 1.8f)
                arcTo(8f, 8f, 0f, false, false, 16f, 12.84f)
                verticalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _NumberCircle132!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle132: ImageVector? = null
