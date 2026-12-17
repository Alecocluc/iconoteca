package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ClosedCaptionDisabled: ImageVector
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
                moveTo(13f, 10f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                lineTo(13f, 10f)
                close()
                moveToRelative(3.5f, 3.5f)
                lineToRelative(1.21f, 1.21f)
                curveToRelative(0.18f, -0.19f, 0.29f, -0.44f, 0.29f, -0.71f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(0.5f)
                close()
                moveTo(8.83f, 6f)
                horizontalLineTo(19f)
                verticalLineToRelative(10.17f)
                lineToRelative(1.98f, 1.98f)
                curveToRelative(0f, -0.05f, 0.02f, -0.1f, 0.02f, -0.16f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(6.83f)
                lineToRelative(2f, 2f)
                close()
                moveToRelative(10.95f, 16.61f)
                lineTo(17.17f, 20f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.05f, 0.02f, -0.1f, 0.02f, -0.15f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.4f, 1.42f)
                close()
                moveTo(7.5f, 13.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(13f)
                horizontalLineToRelative(0.67f)
                lineToRelative(-2.5f, -2.5f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(7.67f, 4.5f)
                lineTo(11f, 13.83f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.32f, 0.16f, -0.59f, 0.4f, -0.78f)
                lineTo(5f, 7.83f)
                verticalLineTo(18f)
                horizontalLineToRelative(10.17f)
                close()
            }
        }.build()
        return _ClosedCaptionDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionDisabled: ImageVector? = null
