package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CertificateOff16: ImageVector
    get() {
        if (_CertificateOff16 != null) {
            return _CertificateOff16!!
        }
        _CertificateOff16 = ImageVector.Builder(
            name = "CertificateOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, -0.02f)
                lineTo(4f, 14.1f)
                lineToRelative(-1.22f, 0.82f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-2.06f)
                curveToRelative(0.6f, 0.35f, 1.27f, 0.56f, 2f, 0.56f)
                reflectiveCurveToRelative(1.4f, -0.21f, 2f, -0.56f)
                verticalLineToRelative(2.06f)
                close()
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(11.29f, 12f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.35f)
                arcToRelative(4f, 4f, 0f, false, false, 0.46f, -0.65f)
                horizontalLineToRelative(2.83f)
                lineTo(2.46f, 3.16f)
                arcTo(1f, 1f, 0f, false, false, 2f, 4f)
                verticalLineToRelative(1.54f)
                curveToRelative(-0.38f, 0.21f, -0.71f, 0.5f, -1f, 0.81f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 0.74f, -1.55f)
                lineToRelative(-0.6f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(4f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(9f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -1.1f, 1.78f)
                lineToRelative(-0.79f, -0.79f)
                arcTo(1f, 1f, 0f, false, false, 14f, 10f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5.12f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(13f)
                close()
                moveToRelative(-1.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8.12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(4.38f)
                close()
            }
        }.build()
        return _CertificateOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CertificateOff16: ImageVector? = null
