package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldDismiss24: ImageVector
    get() {
        if (_ShieldDismiss24 != null) {
            return _ShieldDismiss24!!
        }
        _ShieldDismiss24 = ImageVector.Builder(
            name = "ShieldDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.45f, 2.15f)
                curveTo(14.99f, 4.05f, 17.59f, 5f, 20.25f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(11f)
                curveToRelative(0f, 5f, -2.96f, 8.68f, -8.73f, 10.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0f)
                curveTo(5.96f, 19.68f, 3f, 16f, 3f, 11f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                curveToRelative(2.66f, 0f, 5.26f, -0.94f, 7.8f, -2.85f)
                curveToRelative(0.27f, -0.2f, 0.63f, -0.2f, 0.9f, 0f)
                close()
                moveTo(12f, 3.68f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -7.5f, 2.8f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.26f, 2.45f, 7.38f, 7.5f, 9.44f)
                curveToRelative(5.05f, -2.06f, 7.5f, -5.18f, 7.5f, -9.44f)
                verticalLineTo(6.48f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -7.5f, -2.8f)
                close()
                moveTo(9.28f, 8.22f)
                lineTo(12f, 10.94f)
                lineToRelative(2.73f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -0.07f)
                lineToRelative(0.09f, 0.07f)
                curveToRelative(0.26f, 0.27f, 0.29f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineTo(13.06f, 12f)
                lineToRelative(2.73f, 2.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(12f, 13.06f)
                lineTo(9.28f, 15.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.97f, 0.07f)
                lineToRelative(-0.09f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineTo(10.94f, 12f)
                lineTo(8.22f, 9.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                close()
            }
        }.build()
        return _ShieldDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldDismiss24: ImageVector? = null
