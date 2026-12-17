package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraArrowUp24: ImageVector
    get() {
        if (_CameraArrowUp24 != null) {
            return _CameraArrowUp24!!
        }
        _CameraArrowUp24 = ImageVector.Builder(
            name = "CameraArrowUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.92f, 2.5f)
                curveToRelative(0.8f, 0f, 1.54f, 0.43f, 1.94f, 1.11f)
                lineTo(16.68f, 5f)
                horizontalLineToRelative(2.07f)
                curveTo(20.55f, 5f, 22f, 6.45f, 22f, 8.25f)
                verticalLineToRelative(4.56f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -5.72f, -1.7f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -5.25f, 5.78f)
                arcToRelative(6.59f, 6.59f, 0f, false, false, 1f, 4.11f)
                horizontalLineTo(5.24f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineToRelative(2.08f)
                lineToRelative(0.88f, -1.42f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.91f, -1.08f)
                horizontalLineToRelative(3.8f)
                close()
                moveTo(12f, 9.5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.85f, 2.06f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -3.51f, 3.87f)
                arcTo(3f, 3f, 0f, false, true, 12f, 9.5f)
                close()
                moveToRelative(11f, 8f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-6f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4.8f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(17f, 15.71f)
                verticalLineToRelative(4.79f)
                close()
            }
        }.build()
        return _CameraArrowUp24!!
    }

@Suppress("ObjectPropertyName")
private var _CameraArrowUp24: ImageVector? = null
