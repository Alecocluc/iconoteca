package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewSidebar: ImageVector
    get() {
        if (_ViewSidebar != null) {
            return _ViewSidebar!!
        }
        _ViewSidebar = ImageVector.Builder(
            name = "ViewSidebar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(752f, 333f)
                quadTo(734f, 333f, 720.5f, 319.5f)
                quadTo(707f, 306f, 707f, 288f)
                lineTo(707f, 205f)
                quadTo(707f, 187f, 720.5f, 173.5f)
                quadTo(734f, 160f, 752f, 160f)
                lineTo(835f, 160f)
                quadTo(853f, 160f, 866.5f, 173.5f)
                quadTo(880f, 187f, 880f, 205f)
                lineTo(880f, 288f)
                quadTo(880f, 306f, 866.5f, 319.5f)
                quadTo(853f, 333f, 835f, 333f)
                lineTo(752f, 333f)
                close()
                moveTo(752f, 567f)
                quadTo(734f, 567f, 720.5f, 553.5f)
                quadTo(707f, 540f, 707f, 522f)
                lineTo(707f, 438f)
                quadTo(707f, 420f, 720.5f, 406.5f)
                quadTo(734f, 393f, 752f, 393f)
                lineTo(835f, 393f)
                quadTo(853f, 393f, 866.5f, 406.5f)
                quadTo(880f, 420f, 880f, 438f)
                lineTo(880f, 522f)
                quadTo(880f, 540f, 866.5f, 553.5f)
                quadTo(853f, 567f, 835f, 567f)
                lineTo(752f, 567f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(587f, 160f)
                quadTo(611f, 160f, 629f, 178f)
                quadTo(647f, 196f, 647f, 220f)
                lineTo(647f, 740f)
                quadTo(647f, 764f, 629f, 782f)
                quadTo(611f, 800f, 587f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(752f, 800f)
                quadTo(734f, 800f, 720.5f, 786.5f)
                quadTo(707f, 773f, 707f, 755f)
                lineTo(707f, 672f)
                quadTo(707f, 654f, 720.5f, 640.5f)
                quadTo(734f, 627f, 752f, 627f)
                lineTo(835f, 627f)
                quadTo(853f, 627f, 866.5f, 640.5f)
                quadTo(880f, 654f, 880f, 672f)
                lineTo(880f, 755f)
                quadTo(880f, 773f, 866.5f, 786.5f)
                quadTo(853f, 800f, 835f, 800f)
                lineTo(752f, 800f)
                close()
            }
        }.build()
        return _ViewSidebar!!
    }

@Suppress("ObjectPropertyName")
private var _ViewSidebar: ImageVector? = null
