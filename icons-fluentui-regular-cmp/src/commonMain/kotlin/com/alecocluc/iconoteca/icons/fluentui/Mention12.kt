package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mention12: ImageVector
    get() {
        if (_Mention12 != null) {
            return _Mention12!!
        }
        _Mention12 = ImageVector.Builder(
            name = "Mention12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                curveToRelative(0f, 1.04f, -0.6f, 1.47f, -1.03f, 1.5f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.62f, -0.28f)
                curveTo(8.16f, 7f, 8f, 6.62f, 8f, 6f)
                verticalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, -0.08f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, -1.25f, -0.42f)
                curveTo(4.45f, 3.5f, 3.5f, 4.68f, 3.5f, 6f)
                reflectiveCurveToRelative(0.95f, 2.5f, 2.25f, 2.5f)
                curveToRelative(0.69f, 0f, 1.28f, -0.33f, 1.68f, -0.84f)
                lineToRelative(0.16f, 0.2f)
                curveToRelative(0.38f, 0.45f, 0.9f, 0.66f, 1.44f, 0.63f)
                curveTo(10.1f, 8.44f, 11f, 7.46f, 11f, 6f)
                arcToRelative(5f, 5f, 0f, true, false, -3.33f, 4.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.34f, -0.95f)
                arcTo(4f, 4f, 0f, false, true, 2f, 6f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(0f, 0.9f, -0.62f, 1.5f, -1.25f, 1.5f)
                reflectiveCurveTo(4.5f, 6.9f, 4.5f, 6f)
                reflectiveCurveToRelative(0.62f, -1.5f, 1.25f, -1.5f)
                reflectiveCurveTo(7f, 5.1f, 7f, 6f)
                close()
            }
        }.build()
        return _Mention12!!
    }

@Suppress("ObjectPropertyName")
private var _Mention12: ImageVector? = null
