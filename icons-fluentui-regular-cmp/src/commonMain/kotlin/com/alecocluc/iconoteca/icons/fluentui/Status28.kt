package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Status28: ImageVector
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
                moveTo(19.8f, 4.3f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 3.9f, 3.9f)
                lineToRelative(-7.4f, 7.39f)
                curveToRelative(-0.15f, 0.15f, -0.35f, 0.27f, -0.56f, 0.32f)
                lineToRelative(-4.94f, 1.3f)
                lineToRelative(1.29f, -4.95f)
                curveToRelative(0.05f, -0.21f, 0.17f, -0.4f, 0.32f, -0.56f)
                lineToRelative(7.4f, -7.4f)
                close()
                moveToRelative(4.96f, -1.06f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -6.02f, 0f)
                lineToRelative(-7.39f, 7.4f)
                curveToRelative(-0.34f, 0.34f, -0.59f, 0.77f, -0.71f, 1.25f)
                lineToRelative(-1.62f, 6.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.92f, 0.92f)
                lineToRelative(6.17f, -1.62f)
                curveToRelative(0.48f, -0.12f, 0.9f, -0.37f, 1.25f, -0.71f)
                lineToRelative(7.4f, -7.4f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, -6f)
                close()
                moveTo(15.89f, 4.7f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 7.42f, 7.42f)
                lineToRelative(1.24f, -1.24f)
                arcToRelative(11f, 11f, 0f, true, true, -7.42f, -7.42f)
                lineToRelative(-1.24f, 1.24f)
                close()
            }
        }.build()
        return _Status28!!
    }

@Suppress("ObjectPropertyName")
private var _Status28: ImageVector? = null
