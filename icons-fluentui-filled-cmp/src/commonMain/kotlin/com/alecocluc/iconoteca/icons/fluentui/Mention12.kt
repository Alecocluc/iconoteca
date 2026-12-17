package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mention12: ImageVector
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
            group(
                clipPathData = PathData {
                    moveTo(0f, 0f)
                    horizontalLineToRelative(12f)
                    verticalLineToRelative(12f)
                    horizontalLineTo(0f)
                    close()
                },
            ) {
                path(
                    fill = SolidColor(Color(0xFF000000)),
                ) {
                    moveTo(2f, 6f)
                    arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                    curveToRelative(0f, 1.17f, -0.59f, 1.47f, -0.8f, 1.48f)
                    curveToRelative(-0.1f, 0f, -0.24f, -0.03f, -0.39f, -0.22f)
                    curveToRelative(-0.15f, -0.2f, -0.31f, -0.59f, -0.31f, -1.26f)
                    verticalLineTo(3.75f)
                    arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, -0.37f)
                    curveTo(6.7f, 3.14f, 6.25f, 3f, 5.75f, 3f)
                    curveTo(4.15f, 3f, 3f, 4.43f, 3f, 6f)
                    reflectiveCurveToRelative(1.15f, 3f, 2.75f, 3f)
                    curveToRelative(0.75f, 0f, 1.4f, -0.31f, 1.88f, -0.81f)
                    curveToRelative(0.42f, 0.54f, 1.02f, 0.82f, 1.66f, 0.79f)
                    curveTo(10.6f, 8.9f, 11.5f, 7.63f, 11.5f, 6f)
                    arcToRelative(5.5f, 5.5f, 0f, true, false, -4.05f, 5.3f)
                    arcToRelative(0.75f, 0.75f, 0f, false, false, -0.4f, -1.44f)
                    arcTo(4f, 4f, 0f, false, true, 2f, 6f)
                    close()
                    moveToRelative(5f, 0f)
                    curveToRelative(0f, 0.91f, -0.64f, 1.5f, -1.25f, 1.5f)
                    reflectiveCurveTo(4.5f, 6.91f, 4.5f, 6f)
                    reflectiveCurveToRelative(0.64f, -1.5f, 1.25f, -1.5f)
                    reflectiveCurveTo(7f, 5.09f, 7f, 6f)
                    close()
                }
            }
        }.build()
        return _Mention12!!
    }

@Suppress("ObjectPropertyName")
private var _Mention12: ImageVector? = null
