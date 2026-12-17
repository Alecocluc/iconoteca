package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldCheckmark24: ImageVector
    get() {
        if (_ShieldCheckmark24 != null) {
            return _ShieldCheckmark24!!
        }
        _ShieldCheckmark24 = ImageVector.Builder(
            name = "ShieldCheckmark24",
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
                curveToRelative(0f, 0.34f, -0.01f, 0.67f, -0.04f, 1f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -1.46f, -0.69f)
                verticalLineTo(6.48f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -7.5f, -2.8f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -7.5f, 2.8f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.15f, 2.33f, 7.22f, 7.13f, 9.28f)
                curveToRelative(0.26f, 0.56f, 0.6f, 1.07f, 1f, 1.52f)
                lineToRelative(-0.36f, 0.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0f)
                curveTo(5.96f, 19.68f, 3f, 16f, 3f, 11f)
                verticalLineTo(5.75f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ShieldCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheckmark24: ImageVector? = null
