package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldQuestion24: ImageVector
    get() {
        if (_ShieldQuestion24 != null) {
            return _ShieldQuestion24!!
        }
        _ShieldQuestion24 = ImageVector.Builder(
            name = "ShieldQuestion24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                curveToRelative(2.66f, 0f, 5.26f, -0.94f, 7.8f, -2.85f)
                curveToRelative(0.27f, -0.2f, 0.63f, -0.2f, 0.9f, 0f)
                curveTo(14.99f, 4.05f, 17.59f, 5f, 20.25f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(11f)
                curveToRelative(0f, 5f, -2.96f, 8.68f, -8.73f, 10.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0f)
                curveTo(5.96f, 19.68f, 3f, 16f, 3f, 11f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(1.5f, 0.73f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.26f, 2.45f, 7.38f, 7.5f, 9.44f)
                curveToRelative(5.05f, -2.06f, 7.5f, -5.18f, 7.5f, -9.44f)
                verticalLineTo(6.48f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -7.5f, -2.8f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -7.5f, 2.8f)
                close()
                moveTo(13f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-2.25f, -6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                curveToRelative(0f, 0.45f, -0.25f, 0.74f, -0.78f, 1.27f)
                lineToRelative(-0.05f, 0.05f)
                curveToRelative(-0.47f, 0.46f, -1.17f, 1.16f, -1.17f, 2.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -0.45f, 0.25f, -0.74f, 0.78f, -1.27f)
                lineToRelative(0.05f, -0.05f)
                curveToRelative(0.47f, -0.47f, 1.17f, -1.16f, 1.17f, -2.28f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _ShieldQuestion24!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldQuestion24: ImageVector? = null
