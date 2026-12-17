package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CertificateOff20: ImageVector
    get() {
        if (_CertificateOff20 != null) {
            return _CertificateOff20!!
        }
        _CertificateOff20 = ImageVector.Builder(
            name = "CertificateOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineToRelative(-1.4f, -1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0f)
                lineTo(3.8f, 18.4f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 18f)
                verticalLineToRelative(-2.76f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, 5f, 0f)
                verticalLineTo(18f)
                close()
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.29f, 15f)
                horizontalLineTo(9f)
                verticalLineToRelative(-0.67f)
                curveToRelative(0.09f, -0.1f, 0.17f, -0.22f, 0.24f, -0.33f)
                horizontalLineToRelative(4.05f)
                lineTo(3.46f, 4.16f)
                arcTo(1f, 1f, 0f, false, false, 3f, 5f)
                verticalLineToRelative(2.76f)
                curveToRelative(-0.38f, 0.25f, -0.71f, 0.56f, -1f, 0.91f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 0.74f, -1.55f)
                lineToRelative(-0.6f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(5.5f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
                moveTo(16f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -1.1f, 1.78f)
                lineToRelative(-0.79f, -0.79f)
                arcTo(1f, 1f, 0f, false, false, 17f, 13f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6.12f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-1.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9.12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(6.38f)
                close()
            }
        }.build()
        return _CertificateOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CertificateOff20: ImageVector? = null
