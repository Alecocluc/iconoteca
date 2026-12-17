package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HowToVote: ImageVector
    get() {
        if (_HowToVote != null) {
            return _HowToVote!!
        }
        _HowToVote = ImageVector.Builder(
            name = "HowToVote",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 12.18f)
                lineToRelative(-1.5f, 1.64f)
                lineToRelative(2f, 2.18f)
                horizontalLineToRelative(-13f)
                lineToRelative(2f, -2.18f)
                lineTo(6f, 12.18f)
                lineToRelative(-3f, 3.27f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4.54f)
                lineToRelative(-3f, -3.28f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.59f, 14.42f)
                curveToRelative(0.78f, 0.79f, 2.05f, 0.8f, 2.84f, 0.01f)
                lineToRelative(4.98f, -4.98f)
                curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0f, -2.83f)
                lineToRelative(-3.54f, -3.53f)
                curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0f)
                lineTo(7.09f, 8.04f)
                arcToRelative(2f, 2f, 0f, false, false, -0.01f, 2.82f)
                lineToRelative(3.51f, 3.56f)
                close()
                moveToRelative(2.87f, -9.92f)
                lineToRelative(3.53f, 3.53f)
                lineToRelative(-4.94f, 4.94f)
                lineToRelative(-3.53f, -3.53f)
                lineToRelative(4.94f, -4.94f)
                close()
            }
        }.build()
        return _HowToVote!!
    }

@Suppress("ObjectPropertyName")
private var _HowToVote: ImageVector? = null
