package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Terraform: ImageVector
    get() {
        if (_Terraform != null) {
            return _Terraform!!
        }
        _Terraform = ImageVector.Builder(
            name = "Terraform",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.44f, 0f)
                verticalLineToRelative(7.575f)
                lineToRelative(6.561f, 3.79f)
                verticalLineTo(3.787f)
                close()
                moveToRelative(21.12f, 4.227f)
                lineToRelative(-6.561f, 3.791f)
                verticalLineToRelative(7.574f)
                lineToRelative(6.56f, -3.787f)
                close()
                moveTo(8.72f, 4.23f)
                verticalLineToRelative(7.575f)
                lineToRelative(6.561f, 3.787f)
                verticalLineTo(8.018f)
                close()
                moveToRelative(0f, 8.405f)
                verticalLineToRelative(7.575f)
                lineTo(15.28f, 24f)
                verticalLineToRelative(-7.578f)
                close()
            }
        }.build()
        return _Terraform!!
    }

@Suppress("ObjectPropertyName")
private var _Terraform: ImageVector? = null
