package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandPoint24: ImageVector
    get() {
        if (_HandPoint24 != null) {
            return _HandPoint24!!
        }
        _HandPoint24 = ImageVector.Builder(
            name = "HandPoint24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 4.5f)
                verticalLineToRelative(6.41f)
                lineToRelative(-1.5f, -0.57f)
                arcToRelative(4.34f, 4.34f, 0f, false, false, -5.38f, 2f)
                curveToRelative(-0.3f, 0.55f, -0.03f, 1.22f, 0.51f, 1.46f)
                curveToRelative(5.67f, 2.45f, 7.46f, 4.67f, 8.2f, 6.28f)
                curveToRelative(0.52f, 1.16f, 1.72f, 2.1f, 3.17f, 1.89f)
                lineToRelative(3.45f, -0.54f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.25f, -2.05f)
                lineToRelative(1.15f, -4.63f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -3.87f, -5.84f)
                lineTo(14f, 8.44f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                close()
            }
        }.build()
        return _HandPoint24!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint24: ImageVector? = null
