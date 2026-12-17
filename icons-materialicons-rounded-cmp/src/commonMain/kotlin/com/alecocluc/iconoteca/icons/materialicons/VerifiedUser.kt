package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VerifiedUser: ImageVector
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
                moveToRelative(11.19f, 1.36f)
                lineToRelative(-7f, 3.11f)
                curveTo(3.47f, 4.79f, 3f, 5.51f, 3f, 6.3f)
                verticalLineTo(11f)
                curveToRelative(0f, 5.55f, 3.84f, 10.74f, 9f, 12f)
                curveToRelative(5.16f, -1.26f, 9f, -6.45f, 9f, -12f)
                verticalLineTo(6.3f)
                curveToRelative(0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f)
                lineToRelative(-7f, -3.11f)
                curveToRelative(-0.51f, -0.23f, -1.11f, -0.23f, -1.62f, 0f)
                close()
                moveToRelative(-1.9f, 14.93f)
                lineTo(6.7f, 13.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineTo(10f, 14.17f)
                lineToRelative(5.88f, -5.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineToRelative(-6.59f, 6.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                close()
            }
        }.build()
        return _VerifiedUser!!
    }

@Suppress("ObjectPropertyName")
private var _VerifiedUser: ImageVector? = null
