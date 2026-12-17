package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader2LinesCaret20: ImageVector
    get() {
        if (_TextHeader2LinesCaret20 != null) {
            return _TextHeader2LinesCaret20!!
        }
        _TextHeader2LinesCaret20 = ImageVector.Builder(
            name = "TextHeader2LinesCaret20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(11.55f, 2.46f)
                curveToRelative(0.1f, -0.28f, 0.35f, -0.46f, 0.62f, -0.46f)
                horizontalLineToRelative(2.66f)
                curveToRelative(0.27f, 0f, 0.52f, 0.18f, 0.62f, 0.46f)
                curveToRelative(0.1f, 0.28f, 0.05f, 0.6f, -0.15f, 0.82f)
                lineToRelative(-1.33f, 1.5f)
                curveToRelative(-0.26f, 0.3f, -0.68f, 0.3f, -0.94f, 0f)
                lineToRelative(-1.33f, -1.5f)
                arcToRelative(0.82f, 0.82f, 0f, false, true, -0.15f, -0.82f)
                close()
                moveTo(2.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
                moveTo(2f, 12.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(7.45f, -8.83f)
                curveToRelative(0.25f, -0.52f, 0.88f, -0.78f, 1.4f, -0.63f)
                curveToRelative(0.6f, 0.19f, 0.85f, 0.86f, 0.47f, 1.45f)
                curveToRelative(-0.16f, 0.25f, -0.4f, 0.48f, -0.68f, 0.73f)
                lineToRelative(-0.33f, 0.29f)
                lineToRelative(-0.58f, 0.5f)
                curveTo(9.1f, 6.62f, 8.5f, 7.36f, 8.5f, 8.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9.56f)
                curveToRelative(0.13f, -0.48f, 0.44f, -0.87f, 0.85f, -1.25f)
                arcToRelative(13.52f, 13.52f, 0f, false, true, 0.9f, -0.78f)
                curveToRelative(0.3f, -0.27f, 0.6f, -0.57f, 0.85f, -0.94f)
                curveToRelative(0.7f, -1.08f, 0.3f, -2.55f, -1.03f, -2.95f)
                arcToRelative(2.21f, 2.21f, 0f, false, false, -2.58f, 1.16f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, 0.43f)
                close()
            }
        }.build()
        return _TextHeader2LinesCaret20!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader2LinesCaret20: ImageVector? = null
