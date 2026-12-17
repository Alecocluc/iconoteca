package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HomeRepairService: ImageVector
    get() {
        if (_HomeRepairService != null) {
            return _HomeRepairService!!
        }
        _HomeRepairService = ImageVector.Builder(
            name = "HomeRepairService",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 560f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 380f)
                quadTo(80f, 356f, 98f, 338f)
                quadTo(116f, 320f, 140f, 320f)
                lineTo(280f, 320f)
                lineTo(280f, 220f)
                quadTo(280f, 196f, 298f, 178f)
                quadTo(316f, 160f, 340f, 160f)
                lineTo(620f, 160f)
                quadTo(644f, 160f, 662f, 178f)
                quadTo(680f, 196f, 680f, 220f)
                lineTo(680f, 320f)
                lineTo(820f, 320f)
                quadTo(844f, 320f, 862f, 338f)
                quadTo(880f, 356f, 880f, 380f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(300f, 590f)
                lineTo(300f, 650f)
                lineTo(240f, 650f)
                lineTo(240f, 590f)
                lineTo(140f, 590f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 590f)
                lineTo(720f, 590f)
                lineTo(720f, 650f)
                lineTo(660f, 650f)
                lineTo(660f, 590f)
                lineTo(300f, 590f)
                close()
                moveTo(140f, 380f)
                lineTo(140f, 530f)
                lineTo(240f, 530f)
                lineTo(240f, 470f)
                lineTo(300f, 470f)
                lineTo(300f, 530f)
                lineTo(660f, 530f)
                lineTo(660f, 470f)
                lineTo(720f, 470f)
                lineTo(720f, 530f)
                lineTo(820f, 530f)
                lineTo(820f, 380f)
                lineTo(140f, 380f)
                close()
                moveTo(340f, 320f)
                lineTo(620f, 320f)
                lineTo(620f, 220f)
                lineTo(340f, 220f)
                lineTo(340f, 320f)
                close()
            }
        }.build()
        return _HomeRepairService!!
    }

@Suppress("ObjectPropertyName")
private var _HomeRepairService: ImageVector? = null
