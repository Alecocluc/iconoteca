package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleDown32: ImageVector
    get() {
        if (_ChevronCircleDown32 != null) {
            return _ChevronCircleDown32!!
        }
        _ChevronCircleDown32 = ImageVector.Builder(
            name = "ChevronCircleDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.7f, 14.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(16f, 18.58f)
                lineToRelative(-5.3f, -5.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(5.87f, 5.88f)
                lineToRelative(0.03f, 0.02f)
                lineToRelative(0.08f, 0.08f)
                curveToRelative(0.2f, 0.2f, 0.46f, 0.3f, 0.72f, 0.29f)
                curveToRelative(0.26f, 0f, 0.48f, -0.1f, 0.72f, -0.3f)
                curveToRelative(0.05f, -0.03f, 0.06f, -0.04f, 0.1f, -0.1f)
                lineToRelative(5.89f, -5.87f)
                close()
                moveTo(30f, 16f)
                arcToRelative(14f, 14f, 0f, true, false, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 28f, 0f)
                close()
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
            }
        }.build()
        return _ChevronCircleDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleDown32: ImageVector? = null
