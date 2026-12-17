package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RawOn: ImageVector
    get() {
        if (_RawOn != null) {
            return _RawOn!!
        }
        _RawOn = ImageVector.Builder(
            name = "RawOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 9f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4.31f)
                curveToRelative(0f, 0.38f, 0.31f, 0.69f, 0.69f, 0.69f)
                horizontalLineToRelative(0.11f)
                curveToRelative(0.38f, 0f, 0.69f, -0.31f, 0.69f, -0.69f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.1f)
                lineToRelative(0.72f, 1.59f)
                curveToRelative(0.12f, 0.25f, 0.37f, 0.41f, 0.64f, 0.41f)
                curveToRelative(0.5f, 0f, 0.83f, -0.51f, 0.64f, -0.97f)
                lineTo(7.1f, 12.9f)
                curveToRelative(0.5f, -0.3f, 0.9f, -0.8f, 0.9f, -1.4f)
                verticalLineToRelative(-1f)
                curveTo(8f, 9.68f, 7.32f, 9f, 6.5f, 9f)
                close()
                moveToRelative(0f, 2.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(5f, -2.5f)
                curveToRelative(-0.73f, 0f, -1.37f, 0.5f, -1.55f, 1.21f)
                lineToRelative(-0.97f, 3.89f)
                curveToRelative(-0.12f, 0.46f, 0.23f, 0.9f, 0.7f, 0.9f)
                curveToRelative(0.33f, 0f, 0.62f, -0.23f, 0.7f, -0.55f)
                lineToRelative(0.24f, -0.95f)
                horizontalLineToRelative(1.75f)
                lineToRelative(0.23f, 0.95f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, 1.42f, -0.35f)
                lineToRelative(-0.97f, -3.88f)
                curveTo(12.87f, 9.5f, 12.23f, 9f, 11.5f, 9f)
                close()
                moveToRelative(-0.5f, 3f)
                lineToRelative(0.25f, -1f)
                horizontalLineToRelative(0.5f)
                lineToRelative(0.25f, 1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(8.84f, -2.45f)
                lineToRelative(-0.6f, 2.45f)
                lineToRelative(-0.56f, -2.26f)
                arcToRelative(0.954f, 0.954f, 0f, false, false, -0.94f, -0.74f)
                curveToRelative(-0.45f, 0f, -0.84f, 0.3f, -0.94f, 0.74f)
                lineTo(16.24f, 12f)
                lineToRelative(-0.6f, -2.45f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -1.42f, 0.35f)
                lineToRelative(1.09f, 4.38f)
                curveToRelative(0.12f, 0.42f, 0.5f, 0.72f, 0.93f, 0.72f)
                curveToRelative(0.43f, 0f, 0.81f, -0.3f, 0.92f, -0.72f)
                lineToRelative(0.58f, -2.32f)
                lineToRelative(0.58f, 2.32f)
                curveToRelative(0.11f, 0.42f, 0.49f, 0.72f, 0.92f, 0.72f)
                curveToRelative(0.43f, 0f, 0.81f, -0.3f, 0.92f, -0.72f)
                lineToRelative(1.09f, -4.38f)
                arcToRelative(0.72f, 0.72f, 0f, false, false, -0.7f, -0.9f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -0.71f, 0.55f)
                close()
            }
        }.build()
        return _RawOn!!
    }

@Suppress("ObjectPropertyName")
private var _RawOn: ImageVector? = null
