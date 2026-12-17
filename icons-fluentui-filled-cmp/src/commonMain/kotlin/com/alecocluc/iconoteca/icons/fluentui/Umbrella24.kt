package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Umbrella24: ImageVector
    get() {
        if (_Umbrella24 != null) {
            return _Umbrella24!!
        }
        _Umbrella24 = ImageVector.Builder(
            name = "Umbrella24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 10.91f)
                curveToRelative(0.47f, -0.4f, 1.07f, -0.73f, 1.75f, -0.73f)
                curveToRelative(0.68f, 0f, 1.28f, 0.33f, 1.75f, 0.73f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, 0.68f, 0.71f)
                lineToRelative(0.03f, 0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.24f, 0f)
                arcToRelative(5.6f, 5.6f, 0f, false, true, 0.71f, -0.76f)
                curveToRelative(0.48f, -0.4f, 1.08f, -0.73f, 1.76f, -0.73f)
                curveToRelative(0.67f, 0f, 1.28f, 0.33f, 1.75f, 0.73f)
                curveToRelative(0.23f, 0.2f, 0.41f, 0.4f, 0.54f, 0.54f)
                lineToRelative(0.17f, 0.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, -0.42f)
                curveTo(22f, 6.57f, 17.95f, 2f, 12f, 2f)
                reflectiveCurveTo(2f, 6.57f, 2f, 11.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.42f)
                lineToRelative(0.17f, -0.22f)
                curveToRelative(0.13f, -0.15f, 0.31f, -0.34f, 0.54f, -0.54f)
                curveToRelative(0.47f, -0.4f, 1.08f, -0.73f, 1.75f, -0.73f)
                curveToRelative(0.68f, 0f, 1.28f, 0.33f, 1.76f, 0.73f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, 0.7f, 0.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.25f, 0f)
                lineToRelative(0.03f, -0.05f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 0.68f, -0.7f)
                close()
                moveToRelative(1.75f, 0.27f)
                curveToRelative(-0.24f, 0f, -0.49f, 0.08f, -0.75f, 0.24f)
                verticalLineTo(19f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineToRelative(-7.58f)
                arcToRelative(1.47f, 1.47f, 0f, false, false, -0.75f, -0.24f)
                close()
            }
        }.build()
        return _Umbrella24!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella24: ImageVector? = null
