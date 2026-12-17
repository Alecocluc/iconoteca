package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bot16: ImageVector
    get() {
        if (_Bot16 != null) {
            return _Bot16!!
        }
        _Bot16 = ImageVector.Builder(
            name = "Bot16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 6.5f)
                verticalLineToRelative(-3f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(4.5f, 9.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.35f)
                curveToRelative(0f, 1.3f, 0.6f, 2.25f, 1.55f, 2.84f)
                curveToRelative(0.93f, 0.58f, 2.16f, 0.81f, 3.45f, 0.81f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, 3.45f, -0.8f)
                arcTo(3.18f, 3.18f, 0f, false, false, 13f, 11.34f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(2f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(10.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _Bot16!!
    }

@Suppress("ObjectPropertyName")
private var _Bot16: ImageVector? = null
