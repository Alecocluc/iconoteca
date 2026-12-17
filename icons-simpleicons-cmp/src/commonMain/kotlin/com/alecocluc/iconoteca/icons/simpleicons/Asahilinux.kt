package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Asahilinux: ImageVector
    get() {
        if (_Asahilinux != null) {
            return _Asahilinux!!
        }
        _Asahilinux = ImageVector.Builder(
            name = "Asahilinux",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.835f, 0f)
                lineToRelative(-1.72f, 1.323f)
                verticalLineToRelative(0.97f)
                horizontalLineToRelative(2.178f)
                close()
                moveToRelative(-1.95f, 0.057f)
                lineTo(9.81f, 1.095f)
                lineToRelative(2.076f, 4.153f)
                close()
                moveToRelative(0.23f, 3.768f)
                verticalLineTo(6.22f)
                lineToRelative(-1.057f, -2.113f)
                lineTo(6.43f, 5.678f)
                lineTo(12f, 8.009f)
                lineToRelative(5.57f, -2.331f)
                close()
                moveTo(6.21f, 5.835f)
                lineTo(0.533f, 15.957f)
                lineTo(11.885f, 24f)
                verticalLineTo(8.21f)
                lineTo(6.222f, 5.84f)
                close()
                moveToRelative(11.58f, 0f)
                lineToRelative(-0.012f, 0.004f)
                lineToRelative(-5.6f, 2.345f)
                lineToRelative(7.512f, 10.449f)
                lineToRelative(3.777f, -2.675f)
                close()
                moveToRelative(-3.955f, 7.926f)
                verticalLineToRelative(5.422f)
                lineToRelative(1.952f, -2.711f)
                close()
                moveToRelative(2.864f, 3.981f)
                lineToRelative(-4.411f, 6.135f)
                lineToRelative(5.846f, -4.14f)
                close()
            }
        }.build()
        return _Asahilinux!!
    }

@Suppress("ObjectPropertyName")
private var _Asahilinux: ImageVector? = null
