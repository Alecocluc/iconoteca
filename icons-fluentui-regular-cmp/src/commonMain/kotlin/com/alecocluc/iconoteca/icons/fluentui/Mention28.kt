package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mention28: ImageVector
    get() {
        if (_Mention28 != null) {
            return _Mention28!!
        }
        _Mention28 = ImageVector.Builder(
            name = "Mention28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                curveToRelative(0f, 3.7f, -1.9f, 6f, -4.25f, 6f)
                curveToRelative(-1.55f, 0f, -2.9f, -1f, -3.64f, -2.73f)
                arcTo(5.37f, 5.37f, 0f, false, true, 13.5f, 20f)
                curveTo(10.4f, 20f, 8f, 17.24f, 8f, 14f)
                reflectiveCurveToRelative(2.4f, -6f, 5.5f, -6f)
                curveToRelative(1.6f, 0f, 3f, 0.73f, 4f, 1.88f)
                verticalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.55f)
                curveToRelative(0.1f, 3.07f, 1.64f, 4.2f, 2.75f, 4.2f)
                curveToRelative(1.15f, 0f, 2.75f, -1.2f, 2.75f, -4.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, -6.47f, 9.7f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.88f, 0.16f)
                curveToRelative(0.36f, 0.36f, 0.27f, 0.98f, -0.2f, 1.18f)
                arcTo(12f, 12f, 0f, true, true, 14f, 2f)
                close()
                moveToRelative(-0.5f, 7.5f)
                curveToRelative(-2.14f, 0f, -4f, 1.94f, -4f, 4.5f)
                reflectiveCurveToRelative(1.86f, 4.5f, 4f, 4.5f)
                curveToRelative(2.14f, 0f, 4f, -1.94f, 4f, -4.5f)
                reflectiveCurveToRelative(-1.86f, -4.5f, -4f, -4.5f)
                close()
            }
        }.build()
        return _Mention28!!
    }

@Suppress("ObjectPropertyName")
private var _Mention28: ImageVector? = null
