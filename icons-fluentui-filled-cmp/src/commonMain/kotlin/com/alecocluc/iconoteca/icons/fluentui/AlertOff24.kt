package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertOff24: ImageVector
    get() {
        if (_AlertOff24 != null) {
            return _AlertOff24!!
        }
        _AlertOff24 = ImageVector.Builder(
            name = "AlertOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(3f, 3f)
                curveToRelative(-0.42f, 0.9f, -0.68f, 1.9f, -0.72f, 2.96f)
                verticalLineToRelative(4.26f)
                lineToRelative(-1.41f, 3.16f)
                arcTo(0.95f, 0.95f, 0f, false, false, 3.95f, 18f)
                horizontalLineToRelative(13f)
                lineToRelative(3.77f, 3.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(21f, 17.05f)
                curveToRelative(0f, 0.22f, -0.07f, 0.42f, -0.2f, 0.58f)
                lineTo(7.06f, 3.87f)
                arcTo(7.5f, 7.5f, 0f, false, true, 19.5f, 9.5f)
                verticalLineToRelative(4f)
                lineToRelative(1.42f, 3.15f)
                curveToRelative(0.05f, 0.12f, 0.08f, 0.26f, 0.08f, 0.4f)
                close()
                moveTo(14.96f, 19f)
                arcToRelative(3f, 3f, 0f, false, true, -5.92f, 0f)
                horizontalLineToRelative(5.92f)
                close()
            }
        }.build()
        return _AlertOff24!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOff24: ImageVector? = null
