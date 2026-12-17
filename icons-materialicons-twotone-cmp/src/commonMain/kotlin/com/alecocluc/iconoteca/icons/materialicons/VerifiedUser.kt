package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VerifiedUser: ImageVector
    get() {
        if (_VerifiedUser != null) {
            return _VerifiedUser!!
        }
        _VerifiedUser = ImageVector.Builder(
            name = "VerifiedUser",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1f)
                lineTo(3f, 5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 5.55f, 3.84f, 10.74f, 9f, 12f)
                curveToRelative(5.16f, -1.26f, 9f, -6.45f, 9f, -12f)
                verticalLineTo(5f)
                lineToRelative(-9f, -4f)
                close()
                moveToRelative(7f, 10f)
                curveToRelative(0f, 4.52f, -2.98f, 8.69f, -7f, 9.93f)
                curveToRelative(-4.02f, -1.24f, -7f, -5.41f, -7f, -9.93f)
                verticalLineTo(6.3f)
                lineToRelative(7f, -3.11f)
                lineToRelative(7f, 3.11f)
                verticalLineTo(11f)
                close()
                moveToRelative(-11.59f, 0.59f)
                lineTo(6f, 13f)
                lineToRelative(4f, 4f)
                lineToRelative(8f, -8f)
                lineToRelative(-1.41f, -1.42f)
                lineTo(10f, 14.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 6.3f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.52f, 2.98f, 8.69f, 7f, 9.93f)
                curveToRelative(4.02f, -1.23f, 7f, -5.41f, 7f, -9.93f)
                verticalLineTo(6.3f)
                lineToRelative(-7f, -3.11f)
                lineTo(5f, 6.3f)
                close()
                moveTo(18f, 9f)
                lineToRelative(-8f, 8f)
                lineToRelative(-4f, -4f)
                lineToRelative(1.41f, -1.41f)
                lineTo(10f, 14.17f)
                lineToRelative(6.59f, -6.59f)
                lineTo(18f, 9f)
                close()
            }
        }.build()
        return _VerifiedUser!!
    }

@Suppress("ObjectPropertyName")
private var _VerifiedUser: ImageVector? = null
