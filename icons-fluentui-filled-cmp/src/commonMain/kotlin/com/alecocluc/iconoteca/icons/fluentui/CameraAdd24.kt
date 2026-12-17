package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraAdd24: ImageVector
    get() {
        if (_CameraAdd24 != null) {
            return _CameraAdd24!!
        }
        _CameraAdd24 = ImageVector.Builder(
            name = "CameraAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                lineToRelative(-0.01f, 0.09f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(0.18f)
                curveToRelative(0.04f, 0.2f, 0.2f, 0.37f, 0.4f, 0.4f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.6f)
                curveToRelative(0.05f, 0.2f, 0.2f, 0.36f, 0.41f, 0.4f)
                horizontalLineToRelative(0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.4f)
                lineToRelative(0.01f, -0.1f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.4f)
                verticalLineToRelative(-0.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.4f)
                horizontalLineToRelative(-0.1f)
                lineTo(18f, 17f)
                verticalLineToRelative(-2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.4f)
                lineTo(17.5f, 14f)
                close()
                moveTo(13.92f, 2.5f)
                curveToRelative(0.8f, 0f, 1.54f, 0.43f, 1.94f, 1.11f)
                lineToRelative(0.82f, 1.4f)
                horizontalLineToRelative(2.07f)
                curveTo(20.55f, 5f, 22f, 6.45f, 22f, 8.24f)
                verticalLineToRelative(4.56f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -5.72f, -1.7f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -5.25f, 5.79f)
                arcToRelative(6.51f, 6.51f, 0f, false, false, 1f, 4.1f)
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
            }
        }.build()
        return _CameraAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _CameraAdd24: ImageVector? = null
