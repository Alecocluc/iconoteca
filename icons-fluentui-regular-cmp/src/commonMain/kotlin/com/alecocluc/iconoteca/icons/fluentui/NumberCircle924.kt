package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle924: ImageVector
    get() {
        if (_NumberCircle924 != null) {
            return _NumberCircle924!!
        }
        _NumberCircle924 = ImageVector.Builder(
            name = "NumberCircle924",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 20.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, -17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                close()
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
                moveToRelative(-10f, 0.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -2.25f, -2.25f)
                curveToRelative(0f, 1.26f, 0.9f, 2.25f, 2.25f, 2.25f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(1.17f, 0f, 2.27f, 0.46f, 3.06f, 1.43f)
                curveToRelative(0.77f, 0.96f, 1.19f, 2.33f, 1.19f, 4.07f)
                curveToRelative(0f, 1.39f, -0.26f, 2.74f, -0.93f, 3.77f)
                arcTo(3.77f, 3.77f, 0f, false, true, 12f, 17.5f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -2.95f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, -1f)
                curveToRelative(0.4f, 0.46f, 0.98f, 0.75f, 1.83f, 0.75f)
                curveToRelative(1f, 0f, 1.64f, -0.4f, 2.06f, -1.05f)
                curveToRelative(0.34f, -0.53f, 0.56f, -1.25f, 0.65f, -2.1f)
                arcTo(3.74f, 3.74f, 0f, false, true, 12f, 14f)
                arcToRelative(3.67f, 3.67f, 0f, false, true, -3.75f, -3.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 12f, 6.5f)
                close()
            }
        }.build()
        return _NumberCircle924!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle924: ImageVector? = null
