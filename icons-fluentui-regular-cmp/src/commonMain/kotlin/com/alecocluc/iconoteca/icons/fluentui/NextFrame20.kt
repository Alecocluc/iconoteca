package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NextFrame20: ImageVector
    get() {
        if (_NextFrame20 != null) {
            return _NextFrame20!!
        }
        _NextFrame20 = ImageVector.Builder(
            name = "NextFrame20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(5.45f, 0.21f)
                arcTo(1.25f, 1.25f, 0f, false, false, 8f, 4.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1f, 1.12f, 1.6f, 1.95f, 1.04f)
                lineToRelative(8.5f, -5.8f)
                curveToRelative(0.73f, -0.5f, 0.73f, -1.58f, 0f, -2.07f)
                lineToRelative(-8.5f, -5.7f)
                close()
                moveTo(9f, 4.25f)
                curveToRelative(0f, -0.2f, 0.22f, -0.32f, 0.39f, -0.2f)
                lineToRelative(8.5f, 5.7f)
                curveToRelative(0.15f, 0.1f, 0.15f, 0.32f, 0f, 0.42f)
                lineToRelative(-8.5f, 5.79f)
                curveToRelative(-0.17f, 0.11f, -0.39f, 0f, -0.39f, -0.2f)
                verticalLineTo(4.25f)
                close()
            }
        }.build()
        return _NextFrame20!!
    }

@Suppress("ObjectPropertyName")
private var _NextFrame20: ImageVector? = null
