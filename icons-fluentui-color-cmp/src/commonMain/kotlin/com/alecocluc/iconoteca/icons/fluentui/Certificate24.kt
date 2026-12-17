package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Certificate24: ImageVector
    get() {
        if (_Certificate24 != null) {
            return _Certificate24!!
        }
        _Certificate24 = ImageVector.Builder(
            name = "Certificate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2.71f, 5.81f), end = Offset(12.55f, 19.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 5.75f)
                verticalLineTo(14f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0f, 0.95f, 0.38f, 1.82f, 1f, 2.45f)
                verticalLineTo(18f)
                horizontalLineToRelative(15.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 15.25f)
                verticalLineToRelative(-9.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 3f)
                horizontalLineTo(4.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(23.4f, 21.95f), end = Offset(15.82f, 0.87f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(6.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(6f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF163697), 1f to Color(0xFF29C3FF), center = Offset(6f, 15.06f), radius = 9.4568f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 16f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -6f, 0f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.57f, 0.6f, 0.92f, 1.09f, 0.67f)
                lineToRelative(0.09f, -0.06f)
                lineTo(6f, 20.6f)
                lineToRelative(1.82f, 1.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.17f, -0.5f)
                verticalLineToRelative(-0.11f)
                lineTo(9f, 16f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-15.29f, -18f), radius = 44.6612f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 10f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _Certificate24!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate24: ImageVector? = null
