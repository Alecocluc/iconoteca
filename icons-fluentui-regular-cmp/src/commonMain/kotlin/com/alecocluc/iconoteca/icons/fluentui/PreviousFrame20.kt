package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PreviousFrame20: ImageVector
    get() {
        if (_PreviousFrame20 != null) {
            return _PreviousFrame20!!
        }
        _PreviousFrame20 = ImageVector.Builder(
            name = "PreviousFrame20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(-5.45f, 0.21f)
                curveToRelative(0.83f, -0.55f, 1.95f, 0.04f, 1.95f, 1.04f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1f, -1.12f, 1.6f, -1.95f, 1.04f)
                lineToRelative(-8.5f, -5.8f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.07f)
                lineToRelative(8.5f, -5.7f)
                close()
                moveTo(11f, 4.25f)
                curveToRelative(0f, -0.2f, -0.22f, -0.32f, -0.39f, -0.2f)
                lineToRelative(-8.5f, 5.7f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0f, 0.42f)
                lineToRelative(8.5f, 5.79f)
                curveToRelative(0.17f, 0.11f, 0.39f, 0f, 0.39f, -0.2f)
                verticalLineTo(4.25f)
                close()
            }
        }.build()
        return _PreviousFrame20!!
    }

@Suppress("ObjectPropertyName")
private var _PreviousFrame20: ImageVector? = null
