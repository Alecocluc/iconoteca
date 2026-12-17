package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CertificateOff24: ImageVector
    get() {
        if (_CertificateOff24 != null) {
            return _CertificateOff24!!
        }
        _CertificateOff24 = ImageVector.Builder(
            name = "CertificateOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(16.94f, 18f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                curveToRelative(0.12f, -0.16f, 0.23f, -0.33f, 0.33f, -0.5f)
                horizontalLineToRelative(5.11f)
                lineTo(3.84f, 4.9f)
                curveToRelative(-0.21f, 0.22f, -0.34f, 0.52f, -0.34f, 0.85f)
                verticalLineToRelative(3.92f)
                curveToRelative(-0.58f, 0.34f, -1.1f, 0.8f, -1.5f, 1.33f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.74f, 0.3f, -1.42f, 0.78f, -1.91f)
                lineToRelative(-0.56f, -0.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(9f, 21.25f)
                verticalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.18f, 0.51f)
                lineTo(6f, 20.6f)
                lineToRelative(-1.82f, 1.27f)
                lineToRelative(-0.09f, 0.06f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(18f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 6f, 0f)
                verticalLineToRelative(3.25f)
                close()
                moveTo(6f, 10f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(13.25f, -7f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 5.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, -0.5f, 1.82f, -1.26f, 2.3f)
                lineToRelative(-1.12f, -1.1f)
                curveToRelative(0.51f, -0.17f, 0.88f, -0.64f, 0.88f, -1.2f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(7.68f)
                lineTo(6.18f, 3f)
                horizontalLineToRelative(13.07f)
                close()
                moveToRelative(-2f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.57f)
                lineTo(10.18f, 7f)
                horizontalLineToRelative(7.07f)
                close()
            }
        }.build()
        return _CertificateOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CertificateOff24: ImageVector? = null
