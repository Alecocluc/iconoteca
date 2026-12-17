package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeCircle24: ImageVector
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
                moveTo(14.55f, 6.06f)
                curveToRelative(0.38f, 0.16f, 0.55f, 0.6f, 0.39f, 0.99f)
                lineToRelative(-4.5f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.6f)
                lineToRelative(4.5f, -10.5f)
                curveToRelative(0.16f, -0.38f, 0.6f, -0.55f, 0.99f, -0.39f)
                close()
                moveTo(8.8f, 9.25f)
                curveToRelative(0.27f, 0.3f, 0.25f, 0.78f, -0.06f, 1.06f)
                lineTo(6.87f, 12f)
                lineToRelative(1.88f, 1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, 1.1f)
                lineToRelative(-2.5f, -2.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.12f)
                lineToRelative(2.5f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.06f)
                close()
                moveToRelative(6.38f, 0f)
                curveToRelative(-0.27f, 0.3f, -0.25f, 0.78f, 0.06f, 1.06f)
                lineTo(17.13f, 12f)
                lineToRelative(-1.88f, 1.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1f, 1.1f)
                lineToRelative(2.5f, -2.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.12f)
                lineToRelative(-2.5f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0.06f)
                close()
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                close()
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
            }
        }.build()
        return _CodeCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _CodeCircle24: ImageVector? = null
