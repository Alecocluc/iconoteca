package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ClosedCaptionDisabled: ImageVector
    get() {
        if (_ClosedCaptionDisabled != null) {
            return _ClosedCaptionDisabled!!
        }
        _ClosedCaptionDisabled = ImageVector.Builder(
            name = "ClosedCaptionDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.83f, 4f)
                horizontalLineTo(19f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.05f, -0.01f, 0.1f, -0.02f, 0.16f)
                lineToRelative(-3.38f, -3.38f)
                curveToRelative(0.24f, -0.19f, 0.4f, -0.46f, 0.4f, -0.78f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineTo(17f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                horizontalLineToRelative(-0.17f)
                lineToRelative(-1.83f, -1.83f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(0.17f)
                lineTo(6.83f, 4f)
                close()
                moveToRelative(13.66f, 17.9f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-1.9f, -1.9f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.05f, 0.02f, -0.1f, 0.02f, -0.15f)
                lineToRelative(-0.92f, -0.92f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveTo(11f, 13.83f)
                lineToRelative(-0.83f, -0.83f)
                horizontalLineTo(10f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(0.17f)
                lineTo(6.4f, 9.22f)
                curveToRelative(-0.24f, 0.19f, -0.4f, 0.46f, -0.4f, 0.78f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.17f)
                close()
            }
        }.build()
        return _ClosedCaptionDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionDisabled: ImageVector? = null
