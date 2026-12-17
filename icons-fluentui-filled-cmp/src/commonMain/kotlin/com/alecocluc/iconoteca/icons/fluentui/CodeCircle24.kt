package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeCircle24: ImageVector
    get() {
        if (_CodeCircle24 != null) {
            return _CodeCircle24!!
        }
        _CodeCircle24 = ImageVector.Builder(
            name = "CodeCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                close()
                moveToRelative(-7.06f, -4.95f)
                lineToRelative(-4.5f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.6f)
                lineToRelative(4.5f, -10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.38f, 0.6f)
                close()
                moveTo(8.75f, 10.3f)
                lineTo(6.87f, 12f)
                lineToRelative(1.88f, 1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, 1.1f)
                lineToRelative(-2.5f, -2.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.12f)
                lineToRelative(2.5f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 1.12f)
                close()
                moveToRelative(6.44f, -1.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.06f)
                lineToRelative(2.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.12f)
                lineToRelative(-2.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, -1.12f)
                lineTo(17.13f, 12f)
                lineToRelative(-1.88f, -1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.06f, -1.05f)
                close()
            }
        }.build()
        return _CodeCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _CodeCircle24: ImageVector? = null
