package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingFactory16: ImageVector
    get() {
        if (_BuildingFactory16 != null) {
            return _BuildingFactory16!!
        }
        _BuildingFactory16 = ImageVector.Builder(
            name = "BuildingFactory16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.46f, 2.44f)
                curveToRelative(0.03f, -0.8f, 0.7f, -1.44f, 1.5f, -1.44f)
                horizontalLineToRelative(1.08f)
                curveToRelative(0.8f, 0f, 1.47f, 0.64f, 1.5f, 1.44f)
                lineToRelative(0.42f, 11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.46f, 15f)
                horizontalLineTo(2.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.56f)
                lineToRelative(0.42f, -11f)
                close()
                moveTo(2.96f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.48f)
                lineToRelative(-0.42f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.52f)
                horizontalLineToRelative(1.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.52f)
                lineToRelative(-0.42f, -11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.48f)
                horizontalLineTo(2.96f)
                close()
                moveTo(13.5f, 15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.35f)
                lineTo(11f, 7.29f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.83f, -0.37f)
                lineTo(6.72f, 7.19f)
                lineToRelative(0.05f, 1.3f)
                lineTo(10f, 5.6f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineTo(14f, 5.71f)
                verticalLineToRelative(7.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineTo(6.91f)
                curveToRelative(-0.07f, 0.37f, -0.23f, 0.7f, -0.45f, 1f)
                horizontalLineToRelative(7.04f)
                close()
                moveTo(9f, 14f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _BuildingFactory16!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory16: ImageVector? = null
