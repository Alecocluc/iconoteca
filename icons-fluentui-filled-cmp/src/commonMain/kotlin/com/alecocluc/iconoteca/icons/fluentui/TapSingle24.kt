package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TapSingle24: ImageVector
    get() {
        if (_TapSingle24 != null) {
            return _TapSingle24!!
        }
        _TapSingle24 = ImageVector.Builder(
            name = "TapSingle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.75f, 6f)
                curveToRelative(1.36f, 0f, 1.95f, 0.9f, 2f, 2.33f)
                verticalLineTo(11f)
                lineToRelative(2.87f, 0.41f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.3f, 3.29f)
                lineToRelative(-0.05f, 0.17f)
                lineToRelative(-1.22f, 4.44f)
                curveToRelative(-0.18f, 0.62f, -0.67f, 1.1f, -1.3f, 1.24f)
                lineToRelative(-0.14f, 0.03f)
                lineToRelative(-3.06f, 0.43f)
                curveToRelative(-0.76f, 0.11f, -1.5f, -0.29f, -1.83f, -0.97f)
                lineToRelative(-0.06f, -0.14f)
                lineToRelative(-0.21f, -0.57f)
                arcToRelative(4.13f, 4.13f, 0f, false, false, -1.18f, -1.67f)
                lineToRelative(-0.2f, -0.17f)
                lineToRelative(-1.6f, -1.2f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.27f, -0.16f)
                lineToRelative(-0.14f, -0.07f)
                lineToRelative(-2.2f, -0.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.47f, -0.66f)
                curveToRelative(-0.03f, -0.73f, 0.5f, -1.25f, 1.42f, -1.72f)
                curveToRelative(0.72f, -0.36f, 1.73f, -0.33f, 3.07f, 0.05f)
                lineToRelative(0.27f, 0.08f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -1.54f, 0.58f, -2.51f, 2f, -2.51f)
                close()
                moveToRelative(0f, -3.5f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.3f, 7.99f)
                lineToRelative(0.17f, 0.04f)
                lineToRelative(-0.45f, -0.1f)
                lineToRelative(-1.27f, -0.18f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, -6.75f, 1.02f)
                verticalLineToRelative(0.41f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, -1.67f, -0.07f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 4.67f, -9.1f)
                close()
            }
        }.build()
        return _TapSingle24!!
    }

@Suppress("ObjectPropertyName")
private var _TapSingle24: ImageVector? = null
