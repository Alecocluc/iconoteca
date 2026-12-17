package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Status28: ImageVector
    get() {
        if (_Status28 != null) {
            return _Status28!!
        }
        _Status28 = ImageVector.Builder(
            name = "Status28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.74f, 3.24f)
                arcToRelative(4.25f, 4.25f, 0f, true, true, 6.02f, 6.02f)
                lineToRelative(-7.4f, 7.39f)
                curveToRelative(-0.34f, 0.34f, -0.77f, 0.59f, -1.25f, 0.71f)
                lineToRelative(-6.17f, 1.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.92f)
                lineToRelative(1.62f, -6.17f)
                curveToRelative(0.12f, -0.48f, 0.37f, -0.9f, 0.71f, -1.25f)
                lineToRelative(7.4f, -7.4f)
                close()
                moveTo(14f, 4.5f)
                curveToRelative(0.65f, 0f, 1.28f, 0.06f, 1.89f, 0.19f)
                lineToRelative(1.24f, -1.24f)
                arcToRelative(11f, 11f, 0f, true, false, 7.42f, 7.42f)
                lineToRelative(-1.24f, 1.24f)
                arcTo(9.5f, 9.5f, 0f, true, true, 14f, 4.5f)
                close()
            }
        }.build()
        return _Status28!!
    }

@Suppress("ObjectPropertyName")
private var _Status28: ImageVector? = null
